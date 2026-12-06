export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Bundle {
  id: string;
  customerId: string;
  approvedBy: string;
  externalId?: string;
  attempts: number;
  limitAmount: number;
  term?: number;
  updatedAt: string;
  effectiveDate: string;
  expiryDate?: string;
  ratePercent: number;
  amount: number;
  region?: string;
  feeAmount: number;
  active: boolean;
  riskBand?: string;
  reasonCode: string;
  createdAt: string;
  score?: number;
  reference: string;
  priority: number;
  branchCode?: string;
  note: string;
  productCode: string;
  dueDate?: string;
  currency: string;
  accountId: string;
  status?: string;
  channel: string;
}

export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Partner {
  id: string;
  limitAmount: number;
  branchCode: string;
  currency?: string;
  reasonCode: string;
  createdAt: string;
  term?: number;
  ratePercent: number;
  note: string;
  channel?: string;
  score: number;
  updatedAt: string;
  dueDate?: string;
  active: boolean;
  productCode: string;
  status?: string;
  reference: string;
  priority: number;
  riskBand?: string;
  externalId: string;
  effectiveDate: string;
  expiryDate?: string;
  approvedBy: string;
  region: string;
  accountId?: string;
  amount: number;
  feeAmount: number;
  customerId?: string;
  attempts: number;
}

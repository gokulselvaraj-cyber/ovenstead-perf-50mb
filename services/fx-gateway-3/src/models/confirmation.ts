export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Confirmation {
  id: string;
  expiryDate: string;
  updatedAt: string;
  effectiveDate?: string;
  channel: string;
  limitAmount: number;
  customerId?: string;
  reference: string;
  reasonCode: string;
  status?: string;
  region: string;
  createdAt: string;
  note?: string;
  approvedBy: string;
  accountId: string;
  score?: number;
  active: boolean;
  branchCode: string;
  externalId?: string;
  currency: string;
  amount: number;
  dueDate?: string;
  priority: number;
  attempts: number;
  term?: number;
  feeAmount: number;
  productCode: string;
  riskBand?: string;
  ratePercent: number;
}

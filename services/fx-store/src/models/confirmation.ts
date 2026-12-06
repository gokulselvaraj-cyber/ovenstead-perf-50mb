export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Confirmation {
  id: string;
  riskBand: string;
  active: boolean;
  expiryDate?: string;
  note: string;
  region: string;
  customerId?: string;
  term: number;
  amount: number;
  updatedAt?: string;
  createdAt: string;
  reasonCode: string;
  status?: string;
  reference: string;
  dueDate: string;
  attempts?: number;
  productCode: string;
  priority: number;
  ratePercent?: number;
  accountId: string;
  feeAmount: number;
  approvedBy?: string;
  channel: string;
  branchCode: string;
  score?: number;
  externalId: string;
  effectiveDate: string;
  limitAmount?: number;
  currency: string;
}

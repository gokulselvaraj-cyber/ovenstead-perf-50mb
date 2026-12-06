export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Extract {
  id: string;
  channel: string;
  term: number;
  active?: boolean;
  ratePercent: number;
  externalId: string;
  reasonCode?: string;
  note: string;
  limitAmount: number;
  approvedBy?: string;
  effectiveDate: string;
  expiryDate: string;
  accountId?: string;
  riskBand: string;
  reference: string;
  createdAt?: string;
  feeAmount: number;
  currency: string;
  dueDate?: string;
  attempts: number;
  updatedAt: string;
  productCode?: string;
  score: number;
  amount: number;
  priority?: number;
  customerId: string;
  region: string;
  branchCode?: string;
  status: string;
}

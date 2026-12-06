export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Refund {
  id: string;
  region: string;
  reasonCode: string;
  term?: number;
  attempts: number;
  externalId: string;
  amount?: number;
  accountId: string;
  note: string;
  riskBand?: string;
  limitAmount: number;
  updatedAt: string;
  ratePercent?: number;
  currency: string;
  status: string;
  customerId?: string;
  priority: number;
  createdAt: string;
  productCode?: string;
  expiryDate: string;
  dueDate: string;
  feeAmount?: number;
  branchCode: string;
  score: number;
  reference?: string;
  effectiveDate: string;
  approvedBy: string;
  active?: boolean;
  channel: string;
}

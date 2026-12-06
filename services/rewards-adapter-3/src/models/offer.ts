export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Offer {
  id: string;
  expiryDate: string;
  channel: string;
  amount?: number;
  active: boolean;
  customerId: string;
  externalId?: string;
  riskBand: string;
  status: string;
  priority?: number;
  limitAmount: number;
  updatedAt: string;
  term?: number;
  dueDate: string;
  reference: string;
  attempts?: number;
  feeAmount: number;
  score: number;
  currency?: string;
  ratePercent: number;
  productCode: string;
  approvedBy?: string;
  createdAt: string;
  branchCode: string;
  note?: string;
  region: string;
  accountId: string;
  effectiveDate?: string;
  reasonCode: string;
}
